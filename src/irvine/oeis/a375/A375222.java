package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.a374.A374980;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375222 a(n) is the number of permutations of the multiset 1,1, 2,2, ..., n,n such that exactly one pair k,k stays at its initial locations 2k-1, 2k.
 * @author Gregory Morse
 */
public class A375222 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375222() {
    super(1, new A374980(), (n, v) -> Z.valueOf(n).multiply(v));
  }
}
