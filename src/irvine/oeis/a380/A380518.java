package irvine.oeis.a380;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A380518 Irregular triangle read by rows: T(n,k) is the number of non-isomorphic formulas in conjunctive normal form (CNF) with n variables and k distinct clauses up to permutations of the variables and clauses, 0 &lt;= k &lt;= 3^n.
 * @author Gregory Morse
 */
public class A380518 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final boolean mEmpty;
  private int mN = 0;
  private int mK = 0;
  private Polynomial<Z> mRow;

  protected A380518(final boolean empty) {
    mEmpty = empty;
    mRow = empty ? RING.onePlusXToTheN(1) : RING.one();
  }

  /** Construct the sequence. */
  public A380518() {
    this(true);
  }

  private Polynomial<Z> fixed(final int[] p) {
    // Each variable is absent, positive or negative. Count word cycles
    // of exact length d by removing those of smaller period.
    final Z[] divisors = Jaguar.factor(Functions.LCM.z(p)).divisorsSorted();
    final int[] words = new int[divisors.length];
    Polynomial<Z> res = RING.one();
    for (int i = 0; i < divisors.length; ++i) {
      final int d = divisors[i].intValueExact();
      int cycles = 0;
      for (final int j : p) {
        cycles += Functions.GCD.i(d, j);
      }
      words[i] = Z.THREE.pow(cycles).intValueExact() - (mEmpty ? 0 : 1);
      for (int j = 0; j < i; ++j) {
        if (d % divisors[j].intValueExact() == 0) {
          words[i] -= words[j];
        }
      }
      res = RING.multiply(res, RING.pow(RING.onePlusXToTheN(d), words[i] / d));
    }
    return res;
  }

  @Override
  public Z next() {
    if (mK > mRow.degree()) {
      final IntegerPartition parts = new IntegerPartition(++mN);
      mRow = RING.zero();
      int[] p;
      while ((p = parts.next()) != null) {
        mRow = RING.add(mRow, RING.multiply(fixed(p), IntegerPartition.permCount(p)));
      }
      mK = 0;
    }
    return mRow.coeff(mK++).divide(Functions.FACTORIAL.z(mN));
  }
}
