package irvine.oeis.a353;

import java.util.List;

import irvine.math.z.Z;

/**
 * A353842 Last part of the trajectory of the partition run-sum transformation of n, using Heinz numbers.
 * @author Gregory Morse
 */
public class A353842 extends A353840 {

  @Override
  public Z next() {
    final List<Z> row = trajectory();
    return row.get(row.size() - 1);
  }
}
