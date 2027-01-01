package irvine.oeis.a123;

import irvine.oeis.a022.A022559;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A123567 Recursive sum of 2*Omega(n), where Omega(n) is the sequence A001222.
 * @author Gregory Morse
 */
public class A123567 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A123567() {
    super(1, new A022559().skip(1), n -> n.multiply2().add(3));
  }
}
