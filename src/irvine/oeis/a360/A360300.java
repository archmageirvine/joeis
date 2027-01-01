package irvine.oeis.a360;

import java.util.Collections;
import java.util.Map;

import irvine.math.z.Z;

/**
 * A360300 a(n) is the least term in the n-th row of A360298.
 * @author Gregory Morse
 */
public class A360300 extends A360299 {

  @Override
  protected Z value(final Map<Z, Z> counts) {
    return Collections.min(counts.keySet());
  }
}
