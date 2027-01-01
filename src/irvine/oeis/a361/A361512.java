package irvine.oeis.a361;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A361512 Indices of novel terms in A361511.
 * @author Gregory Morse
 */
public class A361512 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A361512() {
    super(1, 1, new A361511(), new HashSet<Z>()::add);
  }
}
