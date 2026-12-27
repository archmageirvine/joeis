package irvine.oeis.a322;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A322711 Decimal expansion of the sum of reciprocals of the products of 9 consecutive Fibonacci numbers.
 * @author Gregory Morse
 */
public class A322711 extends DecimalExpansionSequence {

  // For t = 1/phi, Binet gives 1/F(n) = sqrt(5) Sum_{j>=0} ((-1)^j t^(2j+1))^n.
  private static final CR RECIPROCAL_FIBONACCI_SUM = new CR() {
    @Override
    protected Z approximate(final int precision) {
      final int bits = Math.max(0, -precision) + 48;
      final Z one = Z.ONE.shiftLeft(bits);
      final Z t = CR.PHI.inverse().getApprox(-bits);
      final Z t2 = one.subtract(t);
      // Sum the first m rows directly and the first m columns of the rest
      // geometrically. The omitted corner is bounded by 10 * t^(2*m*m).
      final int m = ((int) Math.sqrt(bits)) | 1;
      Z a = Z.ZERO;
      Z b = Z.ONE;
      Z sum = Z.ZERO;
      for (int n = 1; n <= m; ++n) {
        sum = sum.add(one.divide(b));
        final Z next = a.add(b);
        a = b;
        b = next;
      }
      Z r = t;
      Z power = CR.PHI.inverse().pow(m + 1).getApprox(-bits);
      final Z step = power.square().shiftRight(bits);
      Z tail = Z.ZERO;
      for (int j = 0; j < m; ++j) {
        // m + 1 is even, so the numerator is always positive.
        tail = tail.add(power.shiftLeft(bits).divide(one.subtract(r)));
        r = r.multiply(t2).shiftRight(bits).negate();
        power = power.multiply(step).shiftRight(bits);
      }
      return scale(sum.add(tail.multiply(CR.FIVE.sqrt().getApprox(-bits)).shiftRight(bits)), -bits - precision);
    }
  };

  /** Construct the sequence. */
  public A322711() {
    super(-6, RECIPROCAL_FIBONACCI_SUM.subtract(CR.valueOf(new Q(46816051, 13933920))).multiply(CR.valueOf(new Q(319, 16380))));
  }
}
