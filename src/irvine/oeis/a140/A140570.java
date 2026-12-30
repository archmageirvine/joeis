package irvine.oeis.a140;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a064.A064664;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A140570 Position of the n-th semiprime A001358(n) in the EKG sequence A064413.
 * @author Gregory Morse
 */
public class A140570 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A140570() {
    super(1, new A001358(), DirectSequence.create(new A064664())::a);
  }
}
