package irvine.oeis.a381;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a380.A380986;

/**
 * A381077 Sorted positions of first appearances in A380986 (product of prime indices minus product of distinct prime indices).
 * @author Gregory Morse
 */
public class A381077 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381077() {
    super(1, 1, new A380986(), new HashSet<Z>()::add);
  }
}
