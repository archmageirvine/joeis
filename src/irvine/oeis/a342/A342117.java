package irvine.oeis.a342;

import java.util.stream.Collectors;

import irvine.oeis.transform.PrimorialClassReversal;

/**
 * A342117 Lexicographically latest sequence of distinct nonnegative integers such that the multisets of frequencies of digits in the primorial base representations of n and of a(n) are the same.
 * @author Gregory Morse
 */
public class A342117 extends PrimorialClassReversal {

  /** Construct the sequence. */
  public A342117() {
    super(digits -> digits.stream().collect(Collectors.groupingBy(d -> d, Collectors.counting())).values().stream().sorted().collect(Collectors.toList()));
  }
}
