package irvine.oeis.a375;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A375053 a(n) = least k such that (n Pi)^(2 k + 1)/(2 k + 1)! &lt; 1.
 * @author Gregory Morse
 */
public class A375053 extends LambdaSequence {

  protected A375053(final CR scale, final int parity) {
    super(0, n -> {
      final CR x = scale.multiply(n);
      long k = 1;
      while (x.pow(2 * k + parity).compareTo(CR.valueOf(Functions.FACTORIAL.z(2 * k + parity))) >= 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }

  /** Construct the sequence. */
  public A375053() {
    this(CR.PI, 1);
  }
}
