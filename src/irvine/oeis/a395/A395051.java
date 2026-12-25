package irvine.oeis.a395;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057163;
import irvine.oeis.a127.A127301;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A395051 Matula-Goebel signatures for plane general trees encoded by A014486 and transposed by A057163.
 * @author Gregory Morse
 */
public class A395051 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A395051() {
    super(0, new A057163(), DirectSequence.create(new A127301())::a);
  }
}
