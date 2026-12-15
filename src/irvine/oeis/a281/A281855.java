package irvine.oeis.a281;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.a033.A033949;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A281855 Number of cyclic group factors in the total decomposition of the abelian non-cyclic group (Z/A033949(n) Z)^x. Row lengths of A281854.
 * @author Gregory Morse
 */
public class A281855 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A281855() {
    super(new A033949(), n -> Z.valueOf(UnitGroup.elementaryDivisors(n).size()));
  }
}
