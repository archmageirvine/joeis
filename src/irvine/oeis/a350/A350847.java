package irvine.oeis.a350;

import irvine.oeis.DirectSequence;
import irvine.oeis.a122.A122111;
import irvine.oeis.a257.A257992;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A350847 Number of even parts in the conjugate of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A350847 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A350847() {
    super(1, DirectSequence.create(new A257992()), new A122111());
  }
}
