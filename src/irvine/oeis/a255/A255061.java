package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A255061 Number of steps to reach 0 when starting from (2^n)-2 and iterating the map x -&gt; x - (number of runs in binary representation of x): a(n) = A255072(A000918(n)).
 * @author Gregory Morse
 */
public class A255061 extends PartialSumSequence {

  /** Construct the sequence. */
  public A255061() {
    super(1, new PrependSequence(new A255071(), Z.ZERO));
  }
}
