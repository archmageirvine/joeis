package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.PellDispersion;

/**
 * A120871 a(n) is the value of j for row n of the fixed-j dispersion for Q = 8.
 * @author Gregory Morse
 */
public class A120871 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A120871() {
    super(1, new PellDispersion.Seeds(6, n -> n.multiply(3).add(n.square().multiply2().sqrt().multiply2())), n -> {
      final Z n2 = n.square().multiply2();
      return n2.subtract(n2.sqrt().square());
    });
  }
}
