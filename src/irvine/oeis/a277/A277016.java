package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a276.A276573;

/**
 * A277016 Squares present in A276573 (the infinite trunk of least squares beanstalk).
 * @author Gregory Morse
 */
public class A277016 extends FilterSequence {

  /** Construct the sequence. */
  public A277016() {
    super(0, new A276573(), Z::isSquare);
  }
}
