package irvine.oeis.a356;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356469 a(n) = [(n + 1)/(1 - 1/r)]  - [n - n/r] where r = sqrt(2) and [] denotes the floor function.
 * @author Gregory Morse
 */
public class A356469 extends LambdaSequence {

  /** Construct the sequence. */
  public A356469() {
    super(0, n -> CR.TWO.add(CR.SQRT2).multiply(n + 1).floor().subtract(n == 0 ? Z.ZERO : CR.ONE.subtract(CR.SQRT2.inverse()).multiply(n).floor()));
  }
}
