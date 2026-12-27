package irvine.oeis.a329;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * A329546 Triangle read by rows: T(n,k) is the number of colored digraphs on n nodes with exactly k colors arbitrarily assigned (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A329546 extends A329541 {

  @Override
  protected Z weight(final int[] sizes) {
    return IntegerPartition.multiplicity(sizes);
  }
}
