package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A371110 Integers whose ternary representation consists of concatenated runs C(1)B(1)A(1)C(2)B(2)A(2)...C(k)B(k)A(k), where A(i) is a run of 1's, B(i) a run of 0's, and C(i) a run of 2's, for i = 1..k.
 * @author Gregory Morse
 */
public class A371110 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A371110() {
    super(1, (a, n) -> new Z(a.toString(), 3), new A371109());
  }
}
