package irvine.oeis.a123;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRingField;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A123301 Triangle read by rows: T(n,k) is the number of specially labeled bicolored nonseparable graphs with k points in one color class and n-k points in the other class. "Special" means there are separate labels 1,2,...,k and 1,2,...,n-k for the two color classes (n &gt;= 2, k = 1,...,n-1).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A123301 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A123301(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A123301() {
    super(2);
  }

  // After Andrew Howroyd

  private static final PolynomialRingField<Q> RING_Y = new PolynomialRingField<>("y", Rationals.SINGLETON);

  // This version of reversion supports non-unit [x^1] coefficient
  // See https://mathworld.wolfram.com/SeriesReversion.html Morse and Feshbach formula
  /**
   * A series reversion that supports non-unit [x^1] coefficient.
   * @param ring ring we are in
   * @param a polynomial
   * @param degree degree of reversion
   * @return reversion
   */
  public static Polynomial<Polynomial<Q>> reversion(final PolynomialRingField<Polynomial<Q>> ring, final Polynomial<Polynomial<Q>> a, final int degree) {
    final Polynomial<Q> c1 = a.coeff(1);
    final Polynomial<Q> inverseC1 = RING_Y.series(RING_Y.one(), c1, degree);
    final Polynomial<Polynomial<Q>> w = ring.empty();
    w.add(RING_Y.zero());
    w.add(inverseC1);
    final List<Polynomial<Q>> aa = new ArrayList<>();
    for (int k = 2; k <= degree; ++k) {
      aa.add(RING_Y.multiply(a.get(k), inverseC1, degree));
    }
    Polynomial<Q> invk = inverseC1;
    for (int k = 2; k <= degree; ++k) {
      invk = RING_Y.multiply(invk, inverseC1, degree);
      final IntegerPartition part = new IntegerPartition(k - 1);
      final int[] j = new int[k];
      int[] p;
      Polynomial<Q> term = RING_Y.zero();
      while ((p = part.next()) != null) {
        IntegerPartition.toCountForm(p, j);
        final int sum = Functions.SUM.i(j);
        Polynomial<Q> prod = RING_Y.one();
        for (int i = 1; i < j.length; ++i) {
          if (j[i] > 0) {
            prod = RING_Y.divide(RING_Y.multiply(prod, RING_Y.pow(aa.get(i - 1), j[i], degree), degree), new Q(Functions.FACTORIAL.z(j[i])));
          }
        }
        Z pr = Z.ONE;
        for (int u = k; u < k + sum; ++u) {
          pr = pr.multiply(u);
        }
        prod = RING_Y.multiply(prod, new Q(pr));
        term = RING_Y.signedAdd((sum & 1) == 0, term, prod);
      }
      w.add(RING_Y.divide(RING_Y.multiply(term, invk, degree), new Q(k)));
    }
    return w;
  }

  private int mN = 0;
  private int mM = 0;
  private Z[][] mBinom = new Z[0][];
  private Z[][] mConnected = new Z[0][];
  private Z[][] mLog = new Z[0][];
  private Z[][][] mP = new Z[0][][];

  private void ensure(final int n) {
    if (n >= mP.length) {
      final int size = 2 * n;
      final Z[][][] p = new Z[size][size][size];
      final Z[][] connected = new Z[size][size];
      final Z[][] log = new Z[size][size];
      final Z[][] binom = new Z[size][];
      for (int i = 0; i < mP.length; ++i) {
        binom[i] = mBinom[i];
        System.arraycopy(mConnected[i], 0, connected[i], 0, mP.length);
        System.arraycopy(mLog[i], 0, log[i], 0, mP.length);
        for (int j = 0; j < mP.length; ++j) {
          System.arraycopy(mP[i][j], 0, p[i][j], 0, mP.length);
        }
      }
      for (int i = mP.length; i < size; ++i) {
        binom[i] = new Z[i + 1];
        for (int j = 0; j <= i; ++j) {
          binom[i][j] = Binomial.binomial(i, j);
        }
      }
      mP = p;
      mConnected = connected;
      mLog = log;
      mBinom = binom;
    }
  }

  // G counts all bipartite graphs, C = log G counts connected graphs.
  private Z connected(final int i, final int j) {
    if (mConnected[i][j] == null) {
      Z c = Z.ONE.shiftLeft((long) i * j);
      for (int a = 0; a <= i; ++a) {
        for (int b = 1; b <= j; ++b) {
          if (a != i || b != j) {
            final Z t = connected(a, b);
            c = c.subtract(t.multiply(mBinom[i][a]).multiply(mBinom[j - 1][b - 1]).shiftLeft((long) (i - a) * (j - b)));
          }
        }
      }
      mConnected[i][j] = c;
    }
    return mConnected[i][j];
  }

  // C_x = G(x,2y)/G(x,y); get the EGF coefficients of log(C_x).
  private Z log(final int i, final int j) {
    if (mLog[i][j] == null) {
      final Z c = connected(i, j);
      mLog[i][j] = c.shiftLeft(j).subtract(c);
    }
    return mLog[i][j];
  }

  // EGF coefficients of P_r = C_x^(-r) via logarithmic differentiation.
  private Z p(final int r, final int i, final int j) {
    if (j == 0) {
      return i == 0 ? Z.ONE : Z.ZERO;
    }
    if (mP[r][i][j] == null) {
      Z s = Z.ZERO;
      for (int b = 1; b <= j; ++b) {
        Z t = Z.ZERO;
        for (int a = b == j ? i : 0; a <= i; ++a) {
          t = t.add(log(a, b).multiply(p(r, i - a, j - b)).multiply(mBinom[i][a]));
        }
        s = s.add(t.multiply(mBinom[j - 1][b - 1]));
      }
      mP[r][i][j] = s.multiply(-r);
    }
    return mP[r][i][j];
  }

  // The block decomposition gives B_x(x C_x, y C_y) = log C_x.
  // Bivariate Lagrange inversion gives B_xy as the coefficient extraction
  // [x^(n-1)y^(m-1)] C_xy C_x^(-n) C_y^(-m), in EGF normalization.
  // Use C_xy C_x^(-n) = (d/dy) P_(n-1) / (1-n).
  protected Z get(final int n, final int m) {
    if (n < 2 || m < 2) {
      return n == 1 && m == 1 ? Z.ONE : Z.ZERO;
    }
    ensure(Math.max(n, m));
    Z s = Z.ZERO;
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < m; ++j) {
        s = s.add(p(n - 1, i, j + 1).multiply(p(m, m - 1 - j, n - 1 - i)).multiply(mBinom[n - 1][i]).multiply(mBinom[m - 1][j]));
      }
    }
    return s.divide(1 - n);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return get(mN - mM + 1, mM);
  }
}
