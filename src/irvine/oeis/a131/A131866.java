package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A131866 Distance of n-th semiprime to nearest square.
 * @author Gregory Morse
 */
public class A131866 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A131866() {
    super(1, new A001358(), n -> {
      final Z root = n.sqrt();
      return n.subtract(root.square()).min(root.add(1).square().subtract(n));
    });
  }
}
