package irvine.oeis.a222;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A222753 Number of odd numbers k such that difference between halving and tripling steps in Collatz (3x+1) trajectory of k is n.
 * @author Gregory Morse
 */
public class A222753 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final List<Z> row = new ArrayList<>();
    A222752.oddStarts(row, ++mN);
    return Z.valueOf(row.size());
  }
}
