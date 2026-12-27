package irvine.oeis.a231;

import irvine.oeis.PrependSequence;
import irvine.oeis.a055.A055881;
import irvine.oeis.a230.A230406;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A231719 After zero, a(n) = largest m such that m! divides the difference between successive nodes A219666(n-1) and A219666(n) in the infinite trunk of the factorial beanstalk.
 * @author Gregory Morse
 */
public class A231719 extends PrependSequence {

  /** Construct the sequence. */
  public A231719() {
    super(0, new DirectTransformSequence(1, new A055881(), new A230406()), 0);
  }
}
