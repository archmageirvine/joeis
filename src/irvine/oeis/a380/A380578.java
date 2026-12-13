package irvine.oeis.a380;

import irvine.math.group.UnitGroup;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380578 Number of nonisomorphic abelian groups of order n which appear as the group of units of the ring Z/kZ taken over every k such that phi(k) = n.
 * @author Gregory Morse
 */
public class A380578 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A380578() {
    super(new A000027(), UnitGroup::numberOfTypes);
  }
}
