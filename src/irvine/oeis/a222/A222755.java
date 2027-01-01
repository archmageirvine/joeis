package irvine.oeis.a222;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A222755 Greatest odd number k such that difference between halving and tripling steps in Collatz (3x+1) trajectory of k is n, or 0 if there is no such k.
 * @author Gregory Morse
 */
public class A222755 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final List<Z> row = new ArrayList<>();
    A222752.oddStarts(row, ++mN);
    return row.isEmpty() ? Z.ZERO : Collections.max(row);
  }
}
