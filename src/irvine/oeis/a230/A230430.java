package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.a219.A219666;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A230430 After zero, gives the numbers where finite side-trees (or "tendrils") of factorial beanstalk branch off from its infinite trunk (A219666).
 * @author Gregory Morse
 */
public class A230430 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A230430() {
    super(0, new A219666().skip(1), v -> v.xor(Z.ONE));
  }
}
