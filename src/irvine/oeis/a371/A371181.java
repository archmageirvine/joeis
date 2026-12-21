package irvine.oeis.a371;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a370.A370820;

/**
 * A371181 Sorted list of positions of first appearances in the sequence A370820, which counts distinct divisors of prime indices.
 * @author Gregory Morse
 */
public class A371181 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A371181() {
    super(1, 1, new A370820(), new HashSet<Z>()::add);
  }
}
