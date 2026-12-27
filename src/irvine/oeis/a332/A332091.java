package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332091 Decimal expansion of the arithmetic-geometric mean AGM(1, 1, 2) defined as limit of the sequence x(n+1) = P(x(n)) with x(0) = (1, 1, 2) and P(a,b,c) = ((a + b + c)/3, sqrt((ab + ac + bc)/3), (abc)^(1/3)).
 * @author Gregory Morse
 */
public class A332091 extends DecimalExpansionSequence {

  protected A332091(final int b, final int c) {
    super(1, new CR() {
      @Override
      protected Z approximate(final int precision) {
        CR x = CR.ONE;
        CR y = CR.valueOf(b);
        CR z = CR.valueOf(c);
        while (true) {
          final CR a1 = x.add(y).add(z).divide(3);
          final CR a2 = x.multiply(y).add(x.multiply(z)).add(y.multiply(z)).divide(3).sqrt();
          final CR a3 = x.multiply(y).multiply(z).pow(CR.ONE_THIRD);
          // Maclaurin's inequalities put the common limit between a3 and a1.
          if (a1.subtract(a3).getApprox(precision - 3).isZero()) {
            return scale(a1.getApprox(precision - 3), -3);
          }
          x = a1;
          y = a2;
          z = a3;
        }
      }
    });
  }

  /** Construct the sequence. */
  public A332091() {
    this(1, 2);
  }
}
