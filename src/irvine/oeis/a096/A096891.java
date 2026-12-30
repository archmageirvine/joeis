package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.a088.A088557;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A096891 Least hypotenuse of primitive Pythagorean triangles with odd leg 2n+1.
 * @author Gregory Morse
 */
public class A096891 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A096891() {
    super(1, new A088557(), (n, b) -> b.square().add(Z.valueOf(2L * n + 1).square()).sqrt());
  }
}
