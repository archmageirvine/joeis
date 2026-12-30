package irvine.oeis.a225;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a226.A226062;
import irvine.oeis.a227.A227753;

/**
 * A225794 Sizes of Garden of Eden partitions in Bulgarian Solitaire, given in the same order as the runlength codes of the corresponding partitions (A227753).
 * @author Gregory Morse
 */
public class A225794 extends A227753 {

  @Override
  public Z next() {
    return Z.valueOf(Arrays.stream(A226062.partition(super.next())).sum());
  }
}
