package irvine.oeis.a360;

import irvine.oeis.InverseSequence;
import irvine.oeis.PrependSequence;

/**
 * A360006 Least positive integer whose prime indices have median n/2. a(1) = 1.
 * @author Gregory Morse
 */
public class A360006 extends InverseSequence {

  /** Construct the sequence. */
  public A360006() {
    super(1, 1, new PrependSequence(1, new A360005(), 1));
  }
}
