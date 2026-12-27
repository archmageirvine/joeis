package irvine.oeis.a052;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EulerTransformUtils;

/**
 * A052315 M-type rooted trees on n nodes.
 * @author Gregory Morse
 */
public class A052315 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    // In 2A = 3xA + EULER(A) - 1, the Euler term contains a(n) once.
    final int n = mA.size();
    final Z term = n == 0 ? Z.ONE : mA.get(n - 1).multiply(3).add(EulerTransformUtils.eulerTransform(mA, n + 1));
    mA.add(term);
    return term;
  }
}
