package irvine.oeis.a230;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A230407 Absolute value of a(n) tells the size of the n-th side-tree ("tendril", A230430(n)) in the factorial beanstalk; the sign tells on which side of the infinite trunk (A219666) it is.
 * @author Gregory Morse
 */
public class A230407 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A230407() {
    this(DirectSequence.create(0, new A230427()));
  }

  private A230407(final DirectSequence size) {
    super(0, new A230430(), v -> size.a(v).multiply(v.isEven() ? 1 : -1));
  }
}
