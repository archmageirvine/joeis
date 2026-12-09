package irvine.oeis.a374;

import irvine.oeis.a347.A347381;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A374483 Record values in A347381, where A347381 is the distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940).
 * sigma(n) in the Doudna-tree (A005940).
 * @author Gregory Morse
 */
public class A374483 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A374483() {
    super(1, new A374482(), new A347381()::a);
  }
}
