package irvine.oeis.a329;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a328.A328773;

/**
 * A329543 Number of colored digraphs on n nodes with 1 to n colors assigned in a fixed order according the node count.
 * @author Gregory Morse
 */
public class A329543 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (s, p) -> s.add(A328773.count(p)));
  }
}
