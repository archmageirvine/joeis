package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A318934 Numbers whose binary expansion begins with exactly two 1's.
 * @author Gregory Morse
 */
public class A318934 extends FilterSequence {

  /** Construct the sequence. */
  public A318934() {
    super(1, new A000027(), t -> Z.THREE.equals(t) || t.toString(2).startsWith("110"));
  }
}
