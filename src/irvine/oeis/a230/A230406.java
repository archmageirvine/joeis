package irvine.oeis.a230;

import irvine.oeis.a034.A034968;
import irvine.oeis.a219.A219666;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A230406 a(n) = A034968(A219666(n)); after zero, the differences between successive nodes in the infinite trunk of the factorial beanstalk (A219666).
 * @author Gregory Morse
 */
public class A230406 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A230406() {
    super(0, new A034968(), new A219666());
  }
}
