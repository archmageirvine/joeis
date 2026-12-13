package irvine.oeis.a132;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132633
 * @author Gregory Morse
 */
public class A132633 extends LambdaSequence {

  /** Construct the sequence. */
  public A132633() {
    super(1, n -> QuadraticFibonacci.rank(1, Z.valueOf(n), 3));
  }
}
