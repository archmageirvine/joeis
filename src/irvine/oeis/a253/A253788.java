package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.HeapLevelSequence;
import irvine.oeis.a252.A252753;

/**
 * A253788 Row products of irregular tables A252753 &amp; A252755.
 * @author Gregory Morse
 */
public class A253788 extends HeapLevelSequence {

  /** Construct the sequence. */
  public A253788() {
    super(new A252753(), Z.ONE, Z::multiply);
  }
}
