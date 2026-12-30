package irvine.oeis.a333;

import java.util.stream.Collectors;

import irvine.oeis.transform.PrimorialClassReversal;

/**
 * A333658 a(n) is the greatest number m not yet in the sequence such that the primorial base expansions of n and of m have the same digits (up to order but with multiplicity).
 * @author Gregory Morse
 */
public class A333658 extends PrimorialClassReversal {

  /** Construct the sequence. */
  public A333658() {
    super(digits -> digits.stream().sorted().collect(Collectors.toList()));
  }
}
