package irvine.oeis.a162;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a033.A033676;
import irvine.oeis.a033.A033677;

/**
 * A162348 List of pairs (i,j) of central factors of n, such that i*j = n, where i is the largest divisor of n &lt;= sqrt(n) and j is the smallest divisor of n &gt;= sqrt(n).
 * @author Gregory Morse
 */
public class A162348 extends InterleaveSequence {

  /** Construct the sequence. */
  public A162348() {
    super(1, new A033676(), new A033677());
  }
}
