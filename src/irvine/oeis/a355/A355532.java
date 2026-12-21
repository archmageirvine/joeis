package irvine.oeis.a355;

import java.util.Arrays;

import irvine.oeis.PrimeIndexRows;

/**
 * A355532 Maximal augmented difference between adjacent reversed prime indices of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A355532 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A355532() {
    super(1, p -> new int[] {Arrays.stream(augmented(p)).max().orElse(0)});
  }
}
