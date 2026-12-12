package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a302.A302257;

/**
 * A327791 Number of ways, up to order, of decomposing (Z/nZ)* as the internal direct product of r cyclic subgroups, where r = rank((Z/nZ)*).
 * @author Gregory Morse
 */
public class A327791 extends Sequence1 {

  private final A302257 mGenerators = new A302257();
  private final A327790 mChoices = new A327790();

  @Override
  public Z next() {
    return mGenerators.next().divide(mChoices.next());
  }
}
