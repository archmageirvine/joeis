package irvine.oeis.a197;

import irvine.math.group.UnitGroup;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A197366 Number of Abelian groups of order 2n which are isomorphic with the group of units of the ring Z/kZ for some k.
 * @author Gregory Morse
 */
public class A197366 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A197366() {
    super(new A000027(), n -> UnitGroup.numberOfTypes(n.multiply2()));
  }
}
