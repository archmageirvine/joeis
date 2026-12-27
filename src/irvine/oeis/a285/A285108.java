package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.oeis.a284.A284578;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285108 a(n) = A001222(A284578(n)).
 * @author Gregory Morse
 */
public class A285108 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A285108() {
    super(0, new A284578(), t -> Functions.BIG_OMEGA.z(t));
  }
}
