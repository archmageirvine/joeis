package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.PellDispersion;

/**
 * A120872 a(n) is the value of k for row n of the fixed-k dispersion for Q = 8.
 * @author Gregory Morse
 */
public class A120872 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A120872() {
    super(1, new PellDispersion.Seeds(6, n -> n.multiply(3).add(n.square().multiply2().sqrt().multiply2()).add(2)), n -> {
      final Z n2 = n.square().multiply2();
      return n2.sqrt().add(1).square().subtract(n2);
    });
  }
}
