package irvine.oeis.a125;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125162 a(n) is the number of primes of the form k! + n, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A125162 extends LambdaSequence {

  /** Construct the sequence. */
  public A125162() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n).filter(k -> Functions.FACTORIAL.z(k).add(n).isProbablePrime()).count()));
  }
}
