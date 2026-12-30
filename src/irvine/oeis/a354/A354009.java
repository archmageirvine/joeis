package irvine.oeis.a354;

import java.util.Arrays;
import java.util.Collections;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A354009 Irregular triangle read by rows in which row n lists the partitions of n into an odd number of equal parts, in nonincreasing order.
 * @author Gregory Morse
 */
public class A354009 extends DivisorRows {

  /** Construct the sequence. */
  public A354009() {
    super(1, 1, n -> Arrays.stream(divisors(n)).filter(Z::isOdd)
      .flatMap(d -> Collections.nCopies(d.intValueExact(), Z.valueOf(n).divide(d)).stream()).toArray(Z[]::new));
  }
}
