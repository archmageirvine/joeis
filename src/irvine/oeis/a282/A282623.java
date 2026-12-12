package irvine.oeis.a282;

import irvine.math.group.UnitGroup;
import irvine.oeis.a033.A033949;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282623 Number of independent cycles of the multiplicative group of integers modulo A033949(n).
 * @author Gregory Morse
 */
public class A282623 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A282623() {
    super(new A033949(), UnitGroup::maximalCyclicSubgroups);
  }
}
