package irvine.oeis.a353;

import java.util.List;

import irvine.math.z.Z;

/**
 * A353841 Length of the trajectory of the partition run-sum transformation of n, using Heinz numbers; a(1) = 0.
 * @author Gregory Morse
 */
public class A353841 extends A353840 {

  @Override
  public Z next() {
    final List<Z> row = trajectory();
    return row.get(0).isOne() ? Z.ZERO : Z.valueOf(row.size());
  }
}
