package irvine.oeis.a117;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A117192 Number of partitions of n into distinct parts with an even rank.
 * @author Gregory Morse
 */
public class A117192 extends LambdaSequence {

  /** Construct the sequence. */
  public A117192() {
    super(1,
      n ->
      IntegerPartition.count(Math.toIntExact(n), p -> p.length > 0 && (Z.valueOf(p[0]).subtract(Z.valueOf(p.length)).isEven() && (p.length == Arrays.stream(p).distinct().count()))));
  }
}
