package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A280455 Number of ways to write n as x*(3x-1)/2 + y*(3y+1)/2 + p(z), where x,y,z are nonnegative integers with z &gt; 0, and p(.) is the partition function given by A000041.
 * @author Gregory Morse
 */
public class A280455 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A280455() {
    super(1,
      Functions.PENTAGONAL::z,
      k -> k.multiply(k.multiply(3).add(1)).divide2(),
      k -> Functions.PARTITIONS.z(k.add(1)));
  }
}
