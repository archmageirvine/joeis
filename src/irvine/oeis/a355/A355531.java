package irvine.oeis.a355;

import java.util.Arrays;

import irvine.oeis.PrimeIndexRows;

/**
 * A355531 Minimal augmented difference between adjacent reversed prime indices of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A355531 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A355531() {
    super(1, p -> new int[] {Arrays.stream(augmented(p)).min().orElse(0)});
  }
}
