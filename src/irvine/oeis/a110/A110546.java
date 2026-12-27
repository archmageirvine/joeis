package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A110546 In degrees, values of interior angles of regular polygons whose angles are integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A110546 extends FiniteSequence {

  /** Construct the sequence. */
  public A110546() {
    super(1, FINITE, new Z[0]);
    for (int k = 3; k <= 360; ++k) {
      if (360 % k == 0) {
        add(Z.valueOf(180 - 360 / k));
      }
    }
  }
}
