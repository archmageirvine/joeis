package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a106.A106749;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403086 a(1) = 1; for n &gt; 1, a(n) = a(n-1) + 3 if n is not already in the sequence, a(n) = a(n-1) + 2 if n is in the sequence but n-3 is not, and a(n) = a(n-1) + 1 if both n and n-3 are in the sequence.
 * @author Gregory Morse
 */
public class A403086 extends PartialSumSequence {

  /** Construct the sequence. */
  public A403086() {
    super(1, new SimpleTransformSequence(0, new A106749(), v -> Z.FOUR.subtract(v)).prepend(1));
  }
}
