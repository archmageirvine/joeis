package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A371106 Integers whose ternary representation consists of concatenated runs A(1)B(1)C(1)A(2)B(2)C(2)...A(k)B(k)C(k), where A(i) is a run of 1's, B(i) a run of 0's, and C(i) a run of 2's, for i = 1..k.
 * @author Gregory Morse
 */
public class A371106 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A371106() {
    super(1, (a, n) -> new Z(a.toString(), 3), new A371105());
  }
}
