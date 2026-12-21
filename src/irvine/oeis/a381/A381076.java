package irvine.oeis.a381;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a066.A066503;

/**
 * A381076 Sorted positions of first appearances in A066503 (n minus squarefree kernel of n).
 * @author Gregory Morse
 */
public class A381076 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381076() {
    super(1, 1, new A066503(), new HashSet<Z>()::add);
  }
}
