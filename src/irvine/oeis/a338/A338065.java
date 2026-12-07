package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a336.A336957;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A338065 Even terms in A336957, divided by 2, in order of appearance.
 * @author Gregory Morse
 */
public class A338065 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A338065() {
    super(1, new FilterSequence(1, new A336957(), FilterSequence.EVEN), Z::divide2);
  }
}
