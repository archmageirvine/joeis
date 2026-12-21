package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A387326 Numbers whose prime factors do not have choosable sets of integer partitions.
 * @author Gregory Morse
 */
public class A387326 extends FilterSequence {

  /** Construct the sequence. */
  public A387326() {
    super(1, new A000027(), n -> !A387180.choosable(n, Functions.PARTITIONS::z));
  }
}
