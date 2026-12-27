package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.oeis.a284.A284576;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285106 a(n) = A001222(A284576(n)).
 * @author Gregory Morse
 */
public class A285106 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A285106() {
    super(0, new A284576(), t -> Functions.BIG_OMEGA.z(t));
  }
}
