package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.oeis.a284.A284577;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285107 a(n) = A001222(A284577(n)).
 * @author Gregory Morse
 */
public class A285107 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A285107() {
    super(0, new A284577(), t -> Functions.BIG_OMEGA.z(t));
  }
}
